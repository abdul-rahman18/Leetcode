class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> mp = new HashSet<>();

        for(List<String> path : paths){
            mp.add(path.get(0));
        }

        for(List<String> path : paths){
            if(!mp.contains(path.get(1))) return path.get(1);
        }

        return new String();
    }
}