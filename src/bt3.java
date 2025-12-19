public class bt3 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        Rectangle[] rectangles = { r1, r2, r3 };

        System.out.println("Thông tin các hình chữ nhật:");
        for (Rectangle r : rectangles) {
            System.out.println(r);
        }

        double maxArea = rectangles[0].getArea();
        for (Rectangle r : rectangles) {
            if (r.getArea() > maxArea) {
                maxArea = r.getArea();
            }
        }

        int count = 0;
        for (Rectangle r : rectangles) {
            if (Double.compare(r.getArea(), maxArea) == 0) {
                count++;
            }
        }

        System.out.println("\nDiện tích lớn nhất: " + maxArea);

        if (count > 1) {
            System.out.println("Có nhiều hình chữ nhật có diện tích lớn nhất:");
        } else {
            System.out.println("Hình chữ nhật có diện tích lớn nhất:");
        }

        for (Rectangle r : rectangles) {
            if (Double.compare(r.getArea(), maxArea) == 0) {
                System.out.println(r);
            }
        }
    }
}
