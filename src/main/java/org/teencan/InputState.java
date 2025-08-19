package org.teencan;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static org.teencan.KeyState.PRESSED;
import static org.teencan.KeyState.RELEASED;

public class InputState {
    private final Map<String, KeyState> input = new ConcurrentHashMap<>();

    public InputState() {
        for (Key key : Key.values()) {
            input.put(key.name(), RELEASED);
        }
    }

    public boolean isKeyPressed(String key) {
        return input.getOrDefault(key, RELEASED).equals(PRESSED);
    }

    public boolean isKeyReleased(String key) {
        return input.getOrDefault(key, RELEASED).equals(RELEASED);
    }

    public void setKeyPressed(String key) {
        input.put(key, PRESSED);
    }

    public void setKeyReleased(String key) {
        input.put(key, RELEASED);
    }
}
