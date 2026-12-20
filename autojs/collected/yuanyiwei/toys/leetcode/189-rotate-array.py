class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        k = k%n
        # if n%k == 0:
        #     step = n//k
        #     for kiter in range(k):
        #         temp = nums[kiter+k*(step-1)]
        #         for loopiter in range(step-1,0,-1):
        #             nums[kiter+k*loopiter] = nums[kiter+k*(loopiter-1)]
        #         nums[kiter] = temp
        # else:
        #     cur = 0
        #     temp = nums[0]

        def rev(lst, start, end):
            l = end-start+1
            for i in range(l//2):
                lst[start+i], lst[start+l-1-i] = lst[start+l-1-i], lst[start+i]


        rev(nums, 0, n-1)
        rev(nums, 0, k-1)
        rev(nums, k, n-1)
