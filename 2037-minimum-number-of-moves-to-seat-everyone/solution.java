class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        //1 3 5 2 4 7
        Arrays.sort(seats);
        Arrays.sort(students);
        int moves=0;
        for(int i=0;i<seats.length;i++){
            moves+=Math.abs(seats[i]-students[i]);
        }
        return moves;
    }
}
