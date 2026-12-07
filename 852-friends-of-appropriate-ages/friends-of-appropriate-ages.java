
class Solution {
    public int numFriendRequests(int[] ages) {

        Arrays.sort(ages);

        int n = ages.length;
        int left = 0;
        int right = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            int age = ages[i];

            if (age < 15) continue;

            while (ages[left] <= age / 2 + 7) {
                left++;
            }

            while (right + 1 < n && ages[right + 1] <= age) {
                right++;
            }

            ans += right - left;
        }

        return ans;
    }
}
