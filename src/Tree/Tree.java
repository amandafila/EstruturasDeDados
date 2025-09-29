package Tree;

public class Tree {
    Node root;

    public Tree(){this.root = null;
    }

    public void insert(int element){
        Node no = new Node(element);
        if(root == null){
            root = no;
        }else{
            insert(no, root);
        }
    }

    private void insert(Node newElement, Node tempRoot){
        if(newElement.element > tempRoot.element){
            if(tempRoot.right == null){
                tempRoot.right = newElement;
            }else{
                insert(newElement, tempRoot.right);
            }
        }else if(newElement.element < tempRoot.element){
            if(tempRoot.left == null){
                tempRoot.left = newElement;
            }else{
                insert(newElement, tempRoot.left);
            }
        }else{
            System.out.println("Elemento já inserido.");
        }
    }

    private Node search(int element, Node tempRoot){
        if (tempRoot == null){
            return null;
        }
        if (tempRoot.element == element) {
            return tempRoot;
        }else if (tempRoot.element < element) {
            return search(element, tempRoot.right);
        }else{
            return search(element, tempRoot.left);
        }
    }

    private Node findParent(int element, Node tempRoot) {
        if (tempRoot == null) {
            return null;
        }
        if (element == root.element) {
            return null;
        }
        if (tempRoot.right != null && tempRoot.right.element == element) {
            return tempRoot;
        }
        if (tempRoot.left != null && tempRoot.left.element == element) {
            return tempRoot;
        }
        if (element < tempRoot.element) {
            return findParent(element, tempRoot.left);
        } else {
            return findParent(element, tempRoot.right);
        }
    }


    public void remove(int element){
        Node parentNode;
        Node removableNode = search(element, root);

        if(element == root.element){
            parentNode = null;
        }else{
            parentNode = findParent(element, root);
        }

        if(removableNode == null){
            System.out.println("Elemento não existe.");
            return;
        }

        Node left = removableNode.left;
        Node right = removableNode.right;

        if(left == null && right == null){
            removerNoFolha(removableNode, parentNode);
        }else if(left != null ^ right != null){
            removerNoUmFilho(removableNode, parentNode);
        }else{
            removerNoDoisFilhos(removableNode, parentNode);
        }

    }

    private void removerNoFolha(Node no, Node parent){
        if(no == root){
            root = null;
        }else{
            if(parent.left == no){
                parent.left = null;
            }else if(parent.right == no){
                parent.right = null;
            }
        }
    }

    private void removerNoUmFilho(Node no, Node parent){
        Node child = (no.left != null) ? no.left : no.right;

        if(no == root){
            root = child;
        } else if(parent.left == no){
            parent.left = child;
        } else if(parent.right == no){
            parent.right = child;
        }
    }

    private void removerNoDoisFilhos(Node no, Node parent){
        Node closest = findClosestNumber(no);
        no.element = closest.element;
        Node closestParent = findParent(closest.element, root);
        removerNoUmFilho(closest, closestParent);
    }

    private Node findClosestNumber(Node node){
        Node oneLeft = node.left;
        Node closest = goRight(oneLeft);
        return closest;
    }

    private Node goRight(Node node){
        if(node.right == null){
            return node;
        }else{
            return goRight(node.right);
        }
    }
}
