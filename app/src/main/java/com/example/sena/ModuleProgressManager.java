package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import java.util.Map;

public class ModuleProgressManager {

    private static final String PREF = "SENA_MODULE_PROGRESS";

    private static String limpiar(String value) {
        if (value == null) return "";
        return value.trim().toUpperCase();
    }

    private static String userPrefix(Context ctx) {
        if (ctx == null) return "guest_";

        SesionManager sesionManager = new SesionManager(ctx);

        String username = sesionManager.getUsername();
        if (!TextUtils.isEmpty(username)) {
            return "user_" + username.trim().toLowerCase() + "_";
        }

        String correo = sesionManager.getCorreo();
        if (!TextUtils.isEmpty(correo)) {
            return "user_" + correo.trim().toLowerCase() + "_";
        }

        return "guest_";
    }

    private static String pref(Context ctx, String key) {
        return userPrefix(ctx) + key;
    }

    private static String seenKey(Context ctx, String moduleKey, String itemId) {
        moduleKey = limpiar(moduleKey);
        itemId = limpiar(itemId);

        return pref(ctx, moduleKey + "_seen_" + itemId);
    }

    private static String modulePrefix(Context ctx, String moduleKey) {
        moduleKey = limpiar(moduleKey);

        return pref(ctx, moduleKey + "_seen_");
    }

    public static void markSeen(Context ctx, String moduleKey, String itemId) {
        if (ctx == null) return;
        if (TextUtils.isEmpty(moduleKey) || TextUtils.isEmpty(itemId)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .putBoolean(seenKey(ctx, moduleKey, itemId), true)
                .apply();
    }

    public static void markUnseen(Context ctx, String moduleKey, String itemId) {
        if (ctx == null) return;
        if (TextUtils.isEmpty(moduleKey) || TextUtils.isEmpty(itemId)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .remove(seenKey(ctx, moduleKey, itemId))
                .apply();
    }

    public static boolean isSeen(Context ctx, String moduleKey, String itemId) {
        if (ctx == null) return false;
        if (TextUtils.isEmpty(moduleKey) || TextUtils.isEmpty(itemId)) return false;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        return sp.getBoolean(seenKey(ctx, moduleKey, itemId), false);
    }

    public static int getSeenCount(Context ctx, String moduleKey) {
        if (ctx == null) return 0;
        if (TextUtils.isEmpty(moduleKey)) return 0;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String prefix = modulePrefix(ctx, moduleKey);

        int count = 0;

        Map<String, ?> all = sp.getAll();

        for (String key : all.keySet()) {
            Object value = all.get(key);

            if (key.startsWith(prefix) && value instanceof Boolean && (Boolean) value) {
                count++;
            }
        }

        return count;
    }

    public static int getTotalCount(String moduleKey) {
        if (TextUtils.isEmpty(moduleKey)) return 0;

        return ModuleStructure.getTotalItemsForModule(limpiar(moduleKey));
    }

    public static boolean isModuleCompleted(Context ctx, String moduleKey) {
        if (ctx == null) return false;
        if (TextUtils.isEmpty(moduleKey)) return false;

        int seen = getSeenCount(ctx, moduleKey);
        int total = getTotalCount(moduleKey);

        return total > 0 && seen >= total;
    }

    public static int getProgressPercent(Context ctx, String moduleKey) {
        if (ctx == null) return 0;
        if (TextUtils.isEmpty(moduleKey)) return 0;

        int seen = getSeenCount(ctx, moduleKey);
        int total = getTotalCount(moduleKey);

        if (total <= 0) return 0;

        int percent = Math.round((seen * 100f) / total);

        if (percent < 0) return 0;
        if (percent > 100) return 100;

        return percent;
    }

    public static String getProgressText(Context ctx, String moduleKey) {
        int seen = getSeenCount(ctx, moduleKey);
        int total = getTotalCount(moduleKey);

        return seen + "/" + total;
    }

    public static void resetModule(Context ctx, String moduleKey) {
        if (ctx == null) return;
        if (TextUtils.isEmpty(moduleKey)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        String prefix = modulePrefix(ctx, moduleKey);

        for (String key : sp.getAll().keySet()) {
            if (key.startsWith(prefix)) {
                editor.remove(key);
            }
        }

        editor.apply();
    }

    public static void resetAll(Context ctx) {
        if (ctx == null) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String prefix = userPrefix(ctx);

        SharedPreferences.Editor editor = sp.edit();

        for (String key : sp.getAll().keySet()) {
            if (key.startsWith(prefix)) {
                editor.remove(key);
            }
        }

        editor.apply();
    }

    public static void markSectionItemsSeen(Context ctx, String moduleKey, String sectionId) {
        if (ctx == null) return;
        if (TextUtils.isEmpty(moduleKey) || TextUtils.isEmpty(sectionId)) return;

        java.util.List<ContenidoItem> items = ModuleStructure.getItems(sectionId);

        if (items == null || items.isEmpty()) return;

        for (ContenidoItem item : items) {
            if (item != null && !TextUtils.isEmpty(item.getId())) {
                markSeen(ctx, moduleKey, item.getId());
            }
        }
    }
}