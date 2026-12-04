public class Main {

    public static void drawTriangle(Turtle t, double size) {
        for (int i = 0; i < 3; i++) {
            t.forward(size);
            t.left(120);
        }
    }

    public static void drawStar(Turtle t, double size) {
        t.penColor("goldenrod");
        t.width(4);
        t.setDirection(0);
        for (int i = 0; i < 5; i++) {
            t.forward(size);
            t.right(144);
        }
    }

    public static void main(String[] args) {
        Turtle t = new Turtle();
        t.speed(10);

        t.penColor("saddlebrown");
        t.width(4);
        t.up();
        t.setPosition(-20, -120, 0);
        t.down();
        for (int i = 0; i < 2; i++) {
            t.forward(40);
            t.right(90);
            t.forward(60);
            t.right(90);
        }

        t.penColor("darkgreen");
        t.width(4);

        t.up();
        t.setPosition(-110, -120, 0);
        t.down();
        drawTriangle(t, 220);

        t.up();
        t.setPosition(-85, -30, 0);
        t.down();
        drawTriangle(t, 170);

        t.up();
        t.setPosition(-60, 60, 0);
        t.down();
        drawTriangle(t, 120);

        t.up();
        t.setPosition(-25, 175, 0);
        t.down();
        drawStar(t, 50);

        t.up();
        t.setPosition(-5, 120, 0);
        t.dot("red", 12);
        t.setPosition(15, 100, 0);
        t.dot("blue", 12);
        t.setPosition(-15, 85, 0);
        t.dot("orange", 12);

        t.setPosition(-35, 20, 0);
        t.dot("blue", 12);
        t.setPosition(25, 10, 0);
        t.dot("red", 12);
        t.setPosition(-5, -10, 0);
        t.dot("gold", 12);

        t.setPosition(-60, -80, 0);
        t.dot("red", 12);
        t.setPosition(0, -90, 0);
        t.dot("gold", 12);
        t.setPosition(55, -85, 0);
        t.dot("blue", 12);

        t.setPosition(-110, -120, 135);
    }
}