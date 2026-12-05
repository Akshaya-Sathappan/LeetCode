class Solution {
    public String alienOrder(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        for(String word : words){
            for(int i = 0; i < word.length(); i++){
                char ch = word.charAt(i);
                graph.putIfAbsent(ch, new HashSet<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        for(int j = 0; j < words.length - 1; j++){
            String word1 = words[j];
            String word2 = words[j + 1];

            if(word1.length() > word2.length() && word1.startsWith(word2)){
                return "";
            }

            int length = Math.min(word1.length(), word2.length());

            for(int k = 0; k < length; k++){
                if(word1.charAt(k) != word2.charAt(k)){
                    if(graph.get(word1.charAt(k)).add(word2.charAt(k))){
                        indegree.put(word2.charAt(k), indegree.get(word2.charAt(k)) + 1);
                    }
                    break;
                }
            }
        }

        Queue<Character> q = new ArrayDeque<>();

        for(char c : indegree.keySet()){
            if(indegree.get(c) == 0){
                q.offer(c);
            }
        }

        StringBuilder str = new StringBuilder();

        while(!q.isEmpty()){
            char chr = q.poll();
            str.append(chr);

            for(char nei : graph.get(chr)){

                indegree.put(nei, indegree.get(nei) - 1);

                if(indegree.get(nei) == 0){
                    q.offer(nei);
                }
            }
        }

        return str.length() == graph.size() ? str.toString() : "";
    }
}