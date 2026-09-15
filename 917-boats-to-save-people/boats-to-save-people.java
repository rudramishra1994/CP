class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count = 0 ; 
        int heaviest = people.length - 1;
        int lightest = 0; 
        while(lightest <= heaviest) {
            if(people[lightest] + people[heaviest] <= limit) {
                lightest++;
            }
            heaviest--;
            count++;
        }
        return count;
    }
}