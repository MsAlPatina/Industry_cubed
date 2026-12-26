

package net.mcreator.industry_cubed;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;

public final class LotoTagStorage extends SavedData {

    private static final String DATA_NAME = "industry_cubed_loto_tags";
    private static final String ENTRIES = "entries";
    private static final String TAGS = "tags";

    private static final SavedData.Factory<LotoTagStorage> FACTORY =
        new SavedData.Factory<>(
            LotoTagStorage::new,
            LotoTagStorage::load,
            null
        );

    private final Map<String, CompoundTag> states = new ConcurrentHashMap<>();

    private LotoTagStorage() {
    }

    public static LotoTagStorage load(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        LotoTagStorage storage = new LotoTagStorage();
        CompoundTag entries = tag.getCompound(ENTRIES);

        for (String key : entries.getAllKeys()) {
            if (!entries.contains(key, Tag.TAG_COMPOUND))
                continue;

            CompoundTag state = entries.getCompound(key).copy();
            String oldOwner = state.getString("owner");

            if (!state.contains(TAGS, Tag.TAG_LIST)) {
                ListTag migrated = new ListTag();

                if (!oldOwner.isEmpty()) {
                    CompoundTag entry = new CompoundTag();
                    entry.putString("name", oldOwner);
                    entry.putString("owner", "Unknown");
                    migrated.add(entry);
                }

                state.put(TAGS, migrated);
            } else {
                ListTag oldList = state.getList(TAGS, Tag.TAG_COMPOUND);

                // Convert legacy string-based tag lists into records.
                if (state.getList(TAGS, Tag.TAG_STRING).size() > 0) {
                    ListTag migrated = new ListTag();

                    for (int i = 0; i < state.getList(TAGS, Tag.TAG_STRING).size(); i++) {
                        String name = state.getList(TAGS, Tag.TAG_STRING).getString(i);

                        CompoundTag entry = new CompoundTag();
                        entry.putString("name", name);
                        entry.putString("owner", "Unknown");
                        migrated.add(entry);
                    }

                    state.put(TAGS, migrated);
                }
            }

            storage.states.put(key, state);
        }

        return storage;
    }

    public static LotoTagStorage get(LevelAccessor level) {
        if (!(level instanceof ServerLevel serverLevel))
            return null;

        return serverLevel.getServer()
            .overworld()
            .getDataStorage()
            .computeIfAbsent(FACTORY, DATA_NAME);
    }

    private static CompoundTag defaultState() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("locked", false);
        tag.putBoolean("open", false);
        tag.put(TAGS, new ListTag());
        return tag;
    }

    public static CompoundTag getOrCreate(LevelAccessor level, String key) {
        LotoTagStorage storage = get(level);

        if (storage == null)
            return defaultState();

        return storage.states.computeIfAbsent(key, k -> {
            storage.setDirty();
            return defaultState();
        });
    }

    private static ListTag getTagList(CompoundTag state) {
        if (!state.contains(TAGS, Tag.TAG_LIST))
            state.put(TAGS, new ListTag());

        return state.getList(TAGS, Tag.TAG_COMPOUND);
    }

    public static List<String> getTags(LevelAccessor level, String key) {
        CompoundTag state = getOrCreate(level, key);
        List<String> result = new ArrayList<>();

        synchronized (state) {
            ListTag tags = getTagList(state);

            for (int i = 0; i < tags.size(); i++)
                result.add(tags.getCompound(i).getString("name"));
        }

        return result;
    }

    public static List<String> getTagDetails(LevelAccessor level, String key) {
        CompoundTag state = getOrCreate(level, key);
        List<String> result = new ArrayList<>();

        synchronized (state) {
            ListTag tags = getTagList(state);

            for (int i = 0; i < tags.size(); i++) {
                CompoundTag entry = tags.getCompound(i);

                String name = entry.getString("name");
                String owner = entry.getString("owner");

                if (owner.isBlank())
                    owner = "Unknown";

                result.add(name + " — Added by " + owner);
            }
        }

        return result;
    }

    public static boolean isLocked(LevelAccessor level, String key) {
        CompoundTag state = getOrCreate(level, key);

        synchronized (state) {
            return !getTagList(state).isEmpty()
                || state.getBoolean("locked");
        }
    }

    // Backward-compatible overload.
    public static boolean addTag(
        LevelAccessor level,
        String key,
        String name
    ) {
        return addTag(level, key, name, "Unknown");
    }

    public static boolean addTag(
        LevelAccessor level,
        String key,
        String name,
        String owner
    ) {
        LotoTagStorage storage = get(level);

        if (storage == null || name == null || name.isBlank())
            return false;

        CompoundTag state = storage.states.computeIfAbsent(
            key, k -> defaultState()
        );

        synchronized (state) {
            ListTag tags = getTagList(state);

            for (int i = 0; i < tags.size(); i++) {
                if (tags.getCompound(i).getString("name").equalsIgnoreCase(name))
                    return false;
            }

            CompoundTag entry = new CompoundTag();
            entry.putString("name", name);
            entry.putString(
                "owner",
                owner == null || owner.isBlank() ? "Unknown" : owner
            );

            tags.add(entry);
            state.putBoolean("locked", true);
        }

        storage.setDirty();
        return true;
    }

    public static boolean removeTag(
        LevelAccessor level,
        String key,
        String name
    ) {
        LotoTagStorage storage = get(level);

        if (storage == null || name == null)
            return false;

        CompoundTag state = storage.states.get(key);

        if (state == null)
            return false;

        boolean removed = false;

        synchronized (state) {
            ListTag tags = getTagList(state);

            for (int i = 0; i < tags.size(); i++) {
                if (tags.getCompound(i).getString("name").equalsIgnoreCase(name)) {
                    tags.remove(i);
                    state.putBoolean("locked", !tags.isEmpty());
                    removed = true;
                    break;
                }
            }
        }

        if (removed)
            storage.setDirty();

        return removed;
    }

    public static void setOpen(
        LevelAccessor level,
        String key,
        boolean open
    ) {
        LotoTagStorage storage = get(level);

        if (storage == null)
            return;

        CompoundTag state = storage.states.computeIfAbsent(
            key, k -> defaultState()
        );

        synchronized (state) {
            state.putBoolean("open", open);
        }

        storage.setDirty();
    }

    public static void removeState(LevelAccessor level, String key) {
        LotoTagStorage storage = get(level);

        if (storage != null && storage.states.remove(key) != null)
            storage.setDirty();
    }

    @Override
    public CompoundTag save(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        CompoundTag entries = new CompoundTag();

        for (Map.Entry<String, CompoundTag> entry : states.entrySet()) {
            synchronized (entry.getValue()) {
                entries.put(entry.getKey(), entry.getValue().copy());
            }
        }

        tag.put(ENTRIES, entries);
        return tag;
    }
}
