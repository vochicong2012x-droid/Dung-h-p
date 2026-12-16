package com.example.custommod.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class BloodDataHelper {
    public static final String TAG_BLOOD_IDS = "CustomModBloodIds";
    public static final String TAG_BLOOD_NAMES = "CustomModBloodNames";
    public static final String TAG_CAT_IDS = "CustomModCatalystIds";
    public static final String TAG_CAT_NAMES = "CustomModCatalystNames";

    public static boolean hasBlood(ItemStack stack) {
        if (stack.isEmpty() || !stack.hasTag() || stack.getTag() == null) return false;
        ListTag list = stack.getTag().getList(TAG_BLOOD_IDS, Tag.TAG_STRING);
        return !list.isEmpty();
    }

    public static void setSingleBlood(ItemStack stack, String entityId, String entityName) {
        setFullData(stack, List.of(entityId), List.of(entityName), List.of(), List.of());
    }

    public static void setFullData(ItemStack stack, List<String> bloodIds, List<String> bloodNames,
                                   List<String> catIds, List<String> catNames) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.put(TAG_BLOOD_IDS, toListTag(bloodIds));
        tag.put(TAG_BLOOD_NAMES, toListTag(bloodNames));
        tag.put(TAG_CAT_IDS, toListTag(catIds));
        tag.put(TAG_CAT_NAMES, toListTag(catNames));
    }

    public static void clearBlood(ItemStack stack) {
        if (!stack.hasTag() || stack.getTag() == null) return;
        CompoundTag tag = stack.getTag();
        tag.remove(TAG_BLOOD_IDS);
        tag.remove(TAG_BLOOD_NAMES);
        tag.remove(TAG_CAT_IDS);
        tag.remove(TAG_CAT_NAMES);
        if (tag.isEmpty()) {
            stack.setTag(null);
        }
    }

    public static List<String> getBloodIds(ItemStack stack) {
        return getStringList(stack, TAG_BLOOD_IDS);
    }

    public static List<String> getBloodNames(ItemStack stack) {
        return getStringList(stack, TAG_BLOOD_NAMES);
    }

    public static List<String> getCatalystIds(ItemStack stack) {
        return getStringList(stack, TAG_CAT_IDS);
    }

    public static List<String> getCatalystNames(ItemStack stack) {
        return getStringList(stack, TAG_CAT_NAMES);
    }

    public static String getJoinedNames(ItemStack stack) {
        List<String> all = new ArrayList<>(getBloodNames(stack));
        all.addAll(getCatalystNames(stack));
        return String.join(" + ", all);
    }

    private static ListTag toListTag(List<String> values) {
        ListTag list = new ListTag();
        for (String v : values) {
            list.add(StringTag.valueOf(v));
        }
        return list;
    }

    private static List<String> getStringList(ItemStack stack, String key) {
        List<String> result = new ArrayList<>();
        if (stack.isEmpty() || !stack.hasTag() || stack.getTag() == null) return result;
        ListTag list = stack.getTag().getList(key, Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++) {
            result.add(list.getString(i));
        }
        return result;
    }
}
