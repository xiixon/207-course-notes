/** Class that defines a rectangle. **/

public class Rectangle {

  /** the width rectangle. */
  private double width;

  /** the height of the rectangle. */
  private double height;

  /**
  * creates rectangle.
   *
  * @param w is the width of the rectangle.
  * @param h is the height of the rectangle.*/
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
  * calculate the area of the rectangle.
  *
  * @return the area of the rectangle.
  */
  public double area() {
    return width * height;
  }

  /**
  * scales the rectangle.
   *
  * @param factor the factor to scale the rectangle by.
  */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
  * scales the rectangle.
   *
  * @param other is another rectangle.
  * @return whether the rectangle is larger than the other rectangle or not.
  */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
