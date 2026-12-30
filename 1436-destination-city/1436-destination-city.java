class Solution {
    public String destCity(List<List<String>> paths) {
        Map<String, Integer> mp = new HashMap<>();

        for(List<String> path : paths){
            mp.put(path.get(0), mp.getOrDefault(path.get(0), 0) + 1);
        }

        for(List<String> path : paths){
            if(!mp.containsKey(path.get(1))) return path.get(1);
        }

        return new String();
    }
}