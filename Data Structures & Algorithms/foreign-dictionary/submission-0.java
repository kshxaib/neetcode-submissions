class Solution {
    public String foreignDictionary(String[] words) {
        List<Set<Integer>> adj = new ArrayList<>();
        for(int i=0; i<26; i++){
            adj.add(new HashSet<>());
        }

        boolean present[] = new boolean[26];
        int uniqueCount = 0;

        for(String word : words){
            for(char ch : word.toCharArray()){
                if(!present[ch - 'a']){
                    present[ch - 'a'] = true;
                    uniqueCount++;
                }
            }
        }

        for(int i=0; i<words.length -1; i++){
            String word1 = words[i];
            String word2 = words[i+1];

            int len = Math.min(word1.length(), word2.length());
            boolean found = false;

            for(int j=0; j<len; j++){
                char ch1 = word1.charAt(j);
                char ch2 = word2.charAt(j);

                if(ch1 != ch2){
                    adj.get(ch1 - 'a').add(ch2 - 'a');
                    found = true;
                    break;
                }
            }

            if(!found && word1.length() > word2.length()){
                return "";
            }
        }

        int indegree[] = new int[26];
        for(int i=0; i<26; i++){
            for(int neighbor : adj.get(i)){
                indegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0; i<26; i++){
            if(present[i] && indegree[i] == 0){
                queue.offer(i);
            }
        }

        StringBuilder result = new StringBuilder();
        while(!queue.isEmpty()){
            int curr = queue.poll();
            result.append((char)(curr + 'a'));

            for(int neighbor : adj.get(curr)){
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if (result.length() != uniqueCount) {
            return "";
        }

        return result.toString();
    }
}
