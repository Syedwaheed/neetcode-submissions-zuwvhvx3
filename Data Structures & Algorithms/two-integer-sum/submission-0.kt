class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val hashMap = HashMap<Int,Int>()

        for(i in nums.indices){
            val need = target - nums[i]
            if(hashMap.containsKey(need)){
                return intArrayOf(hashMap[need]!!,i)
            }
            hashMap[nums[i]] = i
        }
        return intArrayOf()
    }
}
