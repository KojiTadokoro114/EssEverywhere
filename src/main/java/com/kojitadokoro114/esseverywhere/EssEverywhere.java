package com.kojitadokoro114.esseverywhere;

import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Field;

public class EssEverywhere extends JavaPlugin {

    @Override
    public void onLoad() {
        try {
            Class<?> stupidServerChecker = Class.forName("com.earth2me.essentials.utils.VersionUtil");
            Field f = stupidServerChecker.getDeclaredField("supportStatus");
            f.setAccessible(true);
            f.set(null, VersionUtil.SupportStatus.FULL);
        } catch (Exception e) {
            e.printStackTrace();
        }
        getLogger().info("Successfully remove Essentials's disgusted checker.");
    }
}
