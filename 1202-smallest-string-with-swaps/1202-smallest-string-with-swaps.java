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

// class Solution {

//     void dfs(int node, List<List<Integer>> graph,
//              boolean[] visited, List<Integer> component) {

//         visited[node] = true;
//         component.add(node);

//         for (int next : graph.get(node)) {
//             if (!visited[next]) {
//                 dfs(next, graph, visited, component);
//             }
//         }
//     }

//     public String smallestStringWithSwaps(
//         String s, List<List<Integer>> pairs) {

//         int n = s.length();

//         List<List<Integer>> graph = new ArrayList<>();

//         for (int i = 0; i < n; i++) {
//             graph.add(new ArrayList<>());
//         }

//         // Build graph
//         for (List<Integer> pair : pairs) {
//             int a = pair.get(0);
//             int b = pair.get(1);

//             graph.get(a).add(b);
//             graph.get(b).add(a);
//         }

//         boolean[] visited = new boolean[n];
//         char[] ans = s.toCharArray();

//         // Find connected components
//         for (int i = 0; i < n; i++) {

//             if (!visited[i]) {

//                 List<Integer> indices = new ArrayList<>();

//                 dfs(i, graph, visited, indices);

//                 // Collect characters
//                 List<Character> chars = new ArrayList<>();

//                 for (int index : indices) {
//                     chars.add(s.charAt(index));
//                 }

//                 // Sort indices and characters
//                 Collections.sort(indices);
//                 Collections.sort(chars);

//                 // Place sorted characters
//                 for (int j = 0; j < indices.size(); j++) {
//                     ans[indices.get(j)] = chars.get(j);
//                 }
//             }
//         }

//         return new String(ans);
//     }
// }
class Solution {
    private int[][] aux;
    private int[] array;
    private int[] size;    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        aux = new int[n][];
        array = new int[n];
        size = new int[n];
        for(int i = 0; i < n; i++) {
            array[i] = i;
            size[i] = 1;
        }
        char[] str = s.toCharArray();
        for(List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        for(int i = 0; i < n; i++) {
            int root = root(i);
            if(aux[root] == null) aux[root] = new int[26];
            aux[root][str[i] - 'a']++;
        }   
        for(int i = 0; i < n; i++) {
            int root = root(i);
            int index = 0;
            while(aux[root][index] == 0) index++;
            aux[root][index]--;
            str[i] = (char) (index + 'a');
        }
        return new String(str);
    }
    private boolean connected(int p, int q) {
        return root(p) == root(q);
    }
    private int root(int node) {
        while(node != array[node]) {
            array[node] = array[array[node]]; // Path compression
            node = array[node];
        }
        return node;
    }
    private void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);
        if(rootP != rootQ) {
            if(size[rootP] > size[rootQ]) {
                array[rootP] = rootQ;
            } else if(size[rootP] < size[rootQ]) {
                array[rootQ] = rootP;
            } else {
                array[rootP] = rootQ;
                size[rootQ]++;
            }
        }
    }
}