package inheritance;

import objects.Rectangle;

public class square extends Rectangle {

    @Override
    public double calculateParimeter(){
        return sides*length;
    }
}
