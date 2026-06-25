import dp.ActivitySelection;
import dp.LIS;
import dp.ParkingDP;
import graphs.BellmanFord;
import graphs.Dijkstra;
import graphs.FloydWarshall;
import graphs.ParkingGraph;
import graphs.TopologicalSort;
import java.util.Scanner;
import sorting.SortingAlgorithms;
import trees.AVLTree;
import trees.FenwickTree;
import trees.ParkingBST;
import trees.SegmentTree;
import utils.ParkingManager;
import utils.VehicleDAO;
public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        ParkingBST bst =
                new ParkingBST();

        AVLTree avl =
                new AVLTree();

        ParkingManager manager =
                new ParkingManager();

        // LOAD FILE DATA

        manager.loadVehiclesFromFile();

        ParkingGraph graph =
                new ParkingGraph(5);

        SortingAlgorithms sort =
                new SortingAlgorithms();

        ParkingDP dp =
                new ParkingDP();
        BellmanFord bf =
        new BellmanFord();

TopologicalSort topo =
        new TopologicalSort();

ActivitySelection activity =
        new ActivitySelection();

LIS lis =
        new LIS();

FenwickTree fenwick =
        new FenwickTree(5);

SegmentTree segment =
        new SegmentTree(5);

// INSERT SLOTS INTO BST AND AVL

for(int i = 101; i <= 110; i++) {


    avl.insertValue(i);
}

// MARK OCCUPIED SLOTS FROM FILE



        // GRAPH

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);

        while (true) {

            System.out.println(
                    "\n===== PARKSMART ====="
            );

            System.out.println(
                    "1. Display Slots"
            );

            System.out.println(
                    "2. Add Vehicle"
            );

            System.out.println(
                    "3. Remove Vehicle"
            );

            System.out.println(
                    "4. Display Vehicles"
            );

            System.out.println(
                    "5. Calculate Fee"
            );

            System.out.println(
                    "6. AVL Display"
            );

            System.out.println(
                    "7. BFS"
            );

            System.out.println(
                    "8. DFS"
            );

            System.out.println(
                    "9. Dijkstra"
            );

            System.out.println(
                    "10. Floyd Warshall"
            );

            System.out.println(
                    "11. Sorting"
            );

            System.out.println(
                    "12. Knapsack"
            );

           System.out.println(
        "13. Bellman Ford"
);

System.out.println(
        "14. Topological Sort"
);

System.out.println(
        "15. Activity Selection"
);

System.out.println(
        "16. LIS Analysis"
);

System.out.println(
        "17. Fenwick Tree Revenue"
);

System.out.println(
        "18. Segment Tree Analytics"
);

System.out.println(
        "19. Exit"
);

            int choice =
                    sc.nextInt();

            switch (choice) {

                case 1:

                   VehicleDAO dao =
        new VehicleDAO();

dao.displaySlots();

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print(
                            "Vehicle Number: "
                    );

                    String num =
                            sc.nextLine();

                    System.out.print(
                            "Owner Name: "
                    );

                    String owner =
                            sc.nextLine();

                    System.out.print(
                            "Slot ID: "
                    );

                    int slot =
                            sc.nextInt();

                    System.out.print(
                            "Parking Time: "
                    );

                    int time =
                            sc.nextInt();

                   manager.addVehicle(
        num,
        owner,
        slot,
        time
);

                    break;

               case 3:

    sc.nextLine();

    System.out.print(
            "Vehicle Number: "
    );

    String remove =
            sc.nextLine();

    manager.removeVehicle(remove);

    break;

                case 4:

                    manager.displayVehicles();

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print(
                            "Vehicle Number: "
                    );

                    String feeNum =
                            sc.nextLine();

                    manager.calculateFee(
                            feeNum
                    );

                    break;

                case 6:

                    avl.display();

                    break;

                case 7:

                    graph.BFS(0);

                    break;

                case 8:

                    graph.DFS(0);

                    break;

                case 9:

                    int graphData[][] = {
                            {0, 10, 0, 30, 100},
                            {10, 0, 50, 0, 0},
                            {0, 50, 0, 20, 10},
                            {30, 0, 20, 0, 60},
                            {100, 0, 10, 60, 0}
                    };

                    Dijkstra d =
                            new Dijkstra();

                    d.dijkstra(
                            graphData,
                            0
                    );

                    break;

                case 10:

                    int INF = 99999;

                    int fw[][] = {
                            {0, 5, INF, 10},
                            {INF, 0, 3, INF},
                            {INF, INF, 0, 1},
                            {INF, INF, INF, 0}
                    };

                    FloydWarshall f =
                            new FloydWarshall();

                    f.floydWarshall(fw);

                    break;

             case 11:

    int arr[] = {110, 103, 107, 101, 105, 109, 102};

    System.out.println("Before Sorting:");

    sort.display(arr);

    sort.mergeSort(arr, 0, arr.length - 1);

    System.out.println("After Merge Sort:");

    sort.display(arr);

    

    break;

                case 12:

                    int profit[] =
                            {60, 100, 120};

                    int weight[] =
                            {10, 20, 30};

                    int W = 50;

                    int result =
                            dp.knapsack(
                                    W,
                                    weight,
                                    profit,
                                    profit.length
                            );

                    System.out.println(
                            "Maximum Profit = "
                                    + result
                    );

                    break;

               case 13:

    int bellmanGraph[][] = {
            {0,4,0,0},
            {0,0,3,0},
            {0,0,0,2},
            {0,0,0,0}
    };

    bf.bellmanFord(
            bellmanGraph,
            0
    );

    break;

case 14:

    int topoGraph[][] = {
            {0,1,1,0},
            {0,0,0,1},
            {0,0,0,1},
            {0,0,0,0}
    };

    topo.topoSort(
            topoGraph
    );

    break;

case 15:

    activity.selectActivities();

    break;

case 16:

    int demand[] =
            {5,8,10,12,15};

    int length =
            lis.findLIS(demand);

    System.out.println(
            "Parking Demand Trend (LIS) = "
                    + length
    );

    break;

case 17:

    fenwick.update(1,200);
    fenwick.update(2,300);
    fenwick.update(3,500);

    System.out.println(
            "Total Revenue = ₹"
                    + fenwick.query(3)
    );

    break;

case 18:

    int occupancy[] =
            {5,7,3,8,6};

    segment.build(
            occupancy,
            1,
            0,
            occupancy.length - 1
    );

    System.out.println(
            "Segment Tree Built Successfully"
    );

    break;

case 19:

    sc.close();

    System.exit(0);

    break;
                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}