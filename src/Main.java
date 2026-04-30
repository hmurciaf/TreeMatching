/**
 * Time limit: 1.00 s                       Memory limit: 512 MB
 *
 * You are given a tree consisting of n nodes.
 * 
 * A matching is a set of edges where each node is an endpoint of at most one
 * edge. What is the maximum number of edges in a matching?
 * 
 * Input
 * 
 * The first input line contains an integer n: the number of nodes. The nodes
 * are numbered 1,2,...,n.
 * 
 * Then there are n-1 lines describing the edges. Each line contains two
 * integers a and b: there is an edge between nodes a and b.
 * 
 * Output
 * 
 * Print one integer: the maximum number of pairs. (the tree's height, I say)
 * 
 * Constraints
 *   1 ≤ n ≤ 2·10^5
 *   1 ≤ a,b ≤ n
 * 
 * Example
 * 
 * Input:
 * 5
 * 1 2
 * 1 3
 * 3 4
 * 3 5
 *
 * Output:
 * 2
 * 
 * Explanation: One possible matching is (1,2) and (3,4).
 * 
 *        1
 *       / \
 *      2   3
 *         / \
 *        4   5
 * 
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class NodeTree<T> {
    T data;
    List<NodeTree> hijos;

    NodeTree(T data) {
        this.data = data;
        hijos = new ArrayList<NodeTree>();
    }

    void addChild(T data) {
        hijos.add(new NodeTree(data));
    }

    int height() {
        if (this == null)
            return -1; // Árbol vacío
        // Calcular altura de cada subárbol
        int size = hijos.size();
        int high[] = new int[size];
        for (int i = 0; i < size; i++) {
            high[i] = hijos.get(i).height();
        }
        // Usar la mayor altura + 1 <<
        return Arrays.stream(high).max().getAsInt() + 1;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        NodeTree root = new NodeTree(Integer.parseInt(br.readLine()));
        NodeTree active = root;
        for (int i = 0; i < n-1; i++) {
            active.addChild(Integer.parseInt(br.readLine()));
            active.addChild(Integer.parseInt(br.readLine()));
            
        }
    }
}