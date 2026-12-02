// class Solution {
//     public String smallestStringWithSwaps(
//         String s, List<List<Integer>> pairs) {

//         char[] arr = s.toCharArray();

//         boolean changed = true;

//         while (changed) {
//             changed = false;

//             for (List<Integer> pair : pairs) {
//                 int a = pair.get(0);
//                 int b = pair.get(1);

//                 if (arr[a] > arr[b]) {
//                     char temp = arr[a];
//                     arr[a] = arr[b];
//                     arr[b] = temp;

//                     changed = true;
//                 }
//             }
//         }

//         return new String(arr);
//     }
// }
class Solution {

    void dfs(int node, List<List<Integer>> graph,
             boolean[] visited, List<Integer> component) {

        visited[node] = true;
        component.add(node);

        for (int next : graph.get(node)) {
            if (!visited[next]) {
                dfs(next, graph, visited, component);
            }
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Build graph
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        boolean[] visited = new boolean[n];
        char[] ans = s.toCharArray();

        // Find connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();

                dfs(i, graph, visited, indices);

                // Collect characters
                List<Character> chars = new ArrayList<>();

                for (int index : indices) {
                    chars.add(s.charAt(index));
                }

                // Sort indices and characters
                Collections.sort(indices);
                Collections.sort(chars);

                // Place sorted characters
                for (int j = 0; j < indices.size(); j++) {
                    ans[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }
}