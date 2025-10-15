package interfaces;

public class InterfacesApp {
    public static void main(String[] args) {
        Closeable[] boxes1 = {new Box(), new Box()};
        Closeable[] boxes2 = {new Box(), new Box()};
        Closeable[] doors = {new Door(), new Door(), new Door()};
        Closeable[] wardrobes = {new Wardrobe(), new Wardrobe()};



//        closeAll(boxes1, boxes2, doors, wardrobes);

//        Closeable box = new Box();
//        ((Box)box).putItem();
    }

//    public static void closeAll(Closeable[]... closeableThings) {
//        for (int i = 0; i <  closeableThings.length; i++) {
//            for (int j = 0; j < closeableThings[i].length; j++) {
//                closeableThings[i][j].close();
//            }
//        }
//    }
}
