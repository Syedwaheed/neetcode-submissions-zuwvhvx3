class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val groupAnagramList = HashMap<String,MutableList<String>>()
        var result = emptyList<List<String>>()
        for(i in strs){
            val key = i.toCharArray()
                .sorted()
                .joinToString("")
            groupAnagramList.getOrPut(key){mutableListOf()}.add(i)
        }
        return ArrayList(groupAnagramList.values)
    }
}
