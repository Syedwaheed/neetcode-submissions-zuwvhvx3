class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        
        val countS = HashMap<Char,Int>()
        val countT = HashMap<Char,Int>()

        for (i in s){ 
            countS[i] = (countS[i] ?: 0) + 1
            }
        for (i in t){ 
            countT[i] = (countT[i] ?: 0) + 1
            }
        return countS== countT
    }
}
