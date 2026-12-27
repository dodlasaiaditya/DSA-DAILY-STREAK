class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        boolean duplicate = false;
        int result[] = new int[nums1.length];
        int k = 0;

        for (int i = 0; i < nums1.length; i++) {

            for (int j = 0; j < nums2.length; j++) {

                if (nums1[i] == nums2[j]) {

                    duplicate = false;

                    for (int x = 0; x < k; x++) {
                        if (result[x] == nums1[i]) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate == false) {
                        result[k++] = nums1[i];
                    }

                    break;
                }
            }
        }

        return java.util.Arrays.copyOf(result, k);
    }
}