public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();
        joshua.width(3);

        joshua.left(90);

        joshua.up();
        joshua.backward(240);

        joshua.left(90);
        joshua.forward(80);
        joshua.right(90);
        joshua.penColor("purple");
        joshua.down();
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(160);
        joshua.right(90);
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(160);
        joshua.right(90);

        joshua.up();
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(30);
        joshua.left(90);
        joshua.penColor("purple");
        joshua.down();
        joshua.forward(200);
        joshua.right(90);
        joshua.forward(100);
        joshua.right(90);
        joshua.forward(200);
        joshua.right(90);
        joshua.forward(100);
        joshua.right(90);

        joshua.up();
        joshua.right(90);
        joshua.forward(35);
        joshua.left(90);
        joshua.penColor("orange");
        joshua.down();
        joshua.forward(50);
        joshua.right(90);
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(50);
        joshua.right(90);
        joshua.forward(30);
        joshua.right(90);

        joshua.up();
        joshua.forward(110);
        joshua.penColor("green");
        joshua.down();
        for (int side = 0; side < 4; side++) {
            joshua.forward(30);
            joshua.right(90);
        }

        joshua.up();
        joshua.forward(90);
        joshua.left(90);
        joshua.forward(45);
        joshua.right(90);
        joshua.penColor("black");
        joshua.down();
        joshua.forward(110);
        joshua.right(90);
        joshua.forward(120);
        joshua.right(90);
        joshua.forward(110);
        joshua.right(90);
        joshua.forward(120);
        joshua.right(90);

        joshua.up();
        joshua.forward(55);
        joshua.right(90);
        joshua.forward(20);
        joshua.left(90);
        joshua.penColor("orange");
        joshua.down();
        for (int step = 0; step < 36; step++) {
            joshua.forward(7);
            joshua.right(10);
        }

        joshua.up();
        joshua.right(90);
        joshua.forward(40);
        joshua.left(90);

        for (int hour = 0; hour < 12; hour++) {
            if (hour % 3 == 0) {
                joshua.penColor("red");
            } else {
                joshua.penColor("black");
            }
            joshua.forward(30);
            joshua.down();
            joshua.forward(8);
            joshua.up();
            joshua.backward(38);
            joshua.right(30);
        }

        joshua.penColor("red");
        joshua.down();
        joshua.forward(28);
        joshua.backward(28);
        joshua.right(90);
        joshua.forward(18);
        joshua.backward(18);
        joshua.left(90);

        joshua.up();
        joshua.forward(55);
        joshua.left(90);
        joshua.forward(70);
        joshua.right(90);
        joshua.penColor("purple");
        joshua.down();
        joshua.right(30);
        joshua.forward(140);
        joshua.right(120);
        joshua.forward(140);
        joshua.right(120);
        joshua.forward(140);
        joshua.right(90);

        joshua.up();
        joshua.right(90);
        joshua.forward(70);
        joshua.left(90);
        joshua.forward(121);
        joshua.penColor("black");
        joshua.down();
        joshua.forward(30);
        joshua.right(90);
        joshua.penColor("red");
        joshua.forward(20);
        joshua.right(90);
        joshua.forward(10);
        joshua.right(90);
        joshua.forward(20);

        joshua.up();
        joshua.setPosition(-350, -240);
        joshua.setDirection(0);
        joshua.penColor("cyan");
        joshua.down();
        joshua.forward(700);

        joshua.up();
        joshua.setPosition(-215, -240);
        joshua.setDirection(90);
        joshua.penColor("orange");
        joshua.down();
        joshua.forward(40);
        joshua.right(90);
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(40);
        joshua.right(90);
        joshua.forward(30);
        joshua.right(90);

        joshua.penColor("green");

        joshua.up();
        joshua.setPosition(-270, -200);
        joshua.setDirection(0);
        joshua.down();
        joshua.forward(140);
        joshua.left(120);
        joshua.forward(140);
        joshua.left(120);
        joshua.forward(140);

        joshua.up();
        joshua.setPosition(-255, -150);
        joshua.setDirection(0);
        joshua.down();
        joshua.forward(110);
        joshua.left(120);
        joshua.forward(110);
        joshua.left(120);
        joshua.forward(110);

        joshua.up();
        joshua.setPosition(-240, -100);
        joshua.setDirection(0);
        joshua.down();
        joshua.forward(80);
        joshua.left(120);
        joshua.forward(80);
        joshua.left(120);
        joshua.forward(80);

        joshua.up();
        joshua.setPosition(-215, -15);
        joshua.setDirection(0);
        joshua.penColor("yellow");
        joshua.down();
        for (int point = 0; point < 5; point++) {
            joshua.forward(30);
            joshua.right(144);
        }

        joshua.up();
        for (int ball = 0; ball < 5; ball++) {
            joshua.setPosition(-250 + ball * 25, -180);
            if (ball % 2 == 0) {
                joshua.dot("red", 12);
            } else {
                joshua.dot("blue", 12);
            }
        }

        joshua.setPosition(175, -205);
        joshua.setDirection(90);
        joshua.penColor("black");
        joshua.down();
        for (int step = 0; step < 36; step++) {
            joshua.forward(6);
            joshua.right(10);
        }

        joshua.up();
        joshua.setPosition(185, -145);
        joshua.setDirection(90);
        joshua.down();
        for (int step = 0; step < 36; step++) {
            joshua.forward(4.4);
            joshua.right(10);
        }

        joshua.up();
        joshua.setPosition(192, -102);
        joshua.setDirection(90);
        joshua.down();
        for (int step = 0; step < 36; step++) {
            joshua.forward(3.1);
            joshua.right(10);
        }

        joshua.up();
        joshua.setPosition(204, -97);
        joshua.dot("black", 5);
        joshua.setPosition(216, -97);
        joshua.dot("black", 5);
        joshua.setPosition(210, -106);
        joshua.dot("orange", 6);
        for (int button = 0; button < 3; button++) {
            joshua.setPosition(210, -132 - button * 13);
            joshua.dot("black", 6);
        }

        joshua.setPosition(186, -140);
        joshua.setDirection(150);
        joshua.penColor("orange");
        joshua.down();
        joshua.forward(40);

        joshua.up();
        joshua.setPosition(234, -140);
        joshua.setDirection(30);
        joshua.down();
        joshua.forward(40);

        joshua.up();
        joshua.setPosition(188, -84);
        joshua.setDirection(0);
        joshua.penColor("black");
        joshua.down();
        joshua.forward(44);

        joshua.up();
        joshua.setPosition(196, -84);
        joshua.down();
        joshua.forward(28);
        joshua.left(90);
        joshua.forward(22);
        joshua.left(90);
        joshua.forward(28);
        joshua.left(90);
        joshua.forward(22);

        joshua.up();
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                int snowX;
                if (row % 2 == 0) {
                    snowX = -330 + col * 70;
                } else {
                    snowX = -295 + col * 70;
                }
                int snowY = 270 - row * 60;
                if (snowX > -100 && snowX < 100) {
                } else {
                    joshua.setPosition(snowX, snowY);
                    joshua.dot("cyan", 8);
                }
            }
        }
        joshua.hide();
    }
}
