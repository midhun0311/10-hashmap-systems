class ParkingLot {
    String[] arr = new String[10];

    public int park(String p) {
        int idx = Math.abs(p.hashCode()) % arr.length;

        for (int i = 0; i < arr.length; i++) {
            int j = (idx + i) % arr.length;
            if (arr[j] == null) {
                arr[j] = p;
                return j;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        ParkingLot p = new ParkingLot();

        System.out.println(p.park("ABC"));
        System.out.println(p.park("XYZ"));
    }
}