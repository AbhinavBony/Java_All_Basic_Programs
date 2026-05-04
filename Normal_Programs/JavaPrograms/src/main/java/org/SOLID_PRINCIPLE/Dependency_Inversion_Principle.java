package org.SOLID_PRINCIPLE;
interface  WiredMouse{

}
interface WiredKeyBoard{

}
interface WireLessMouse{

}
interface WireLessKeyBoard{

}
interface KeyBoard extends WiredKeyBoard, WireLessKeyBoard{

}
interface Mouse extends WiredMouse, WireLessMouse{

}
class Laptop implements KeyBoard, Mouse {

    private final KeyBoard wirelesskeyboard;
    private final Mouse wirlessmouse;

    public Laptop(KeyBoard wirelesskeyboard, Mouse wirlessmouse) {
        this.wirelesskeyboard = wirelesskeyboard;
        this.wirlessmouse = wirlessmouse;
    }
}
public class Dependency_Inversion_Principle {
}
