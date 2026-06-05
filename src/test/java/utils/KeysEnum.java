package utils;

import org.openqa.selenium.Keys;

public enum KeysEnum {
    ENTER(Keys.ENTER),
    CONTROL(Keys.CONTROL),
    ESCAPE(Keys.ESCAPE),
    BACK_SPACE(Keys.BACK_SPACE),
    TAB(Keys.TAB),
    SHIFT(Keys.SHIFT),
    ALT(Keys.ALT);

    private final Keys key;

    KeysEnum(Keys key) {
        this.key = key;
    }

    public Keys getKey() {
        return key;
    }
}
