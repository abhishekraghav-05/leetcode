class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int i = 0;
        int n = students.length;
        int count = 0;

        while(i < n) {
            int a = 0, b = 0;
            int maxSeat = 0, maxSt = 0;
            for(int j = 0; j < n; j++) {
                if(seats[j] > maxSeat) {
                    maxSeat = seats[j];
                    a = j;
                }
            }

            for(int j = 0; j < n; j++) {
                if(students[j] > maxSt) {
                    maxSt = students[j];
                    b = j;
                }
            }

            count += Math.abs(maxSeat - maxSt);

            seats[a] = 0;
            students[b] = 0;
            i++;
        }

        return count;
    }
}