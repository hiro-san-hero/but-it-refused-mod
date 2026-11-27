
package com.hyperhero.butrefused;

import net.fabricmc.api.ClientModInitializer;

public class ButItRefusedClient implements ClientModInitializer {

    private static boolean playing = false;

    @Override
    public void onInitializeClient() {
        System.out.println("[But It Refused] Mod loaded!");
    }

    public static void playClip() {
        playing = true;
        System.out.println("[But It Refused] Totem activated!");
    }

    public static void stopClip() {
        playing = false;
    }

    public static boolean isPlaying() {
        return playing;
    }
}
