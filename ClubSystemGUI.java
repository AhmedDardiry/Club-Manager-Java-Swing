import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// 1. DATA MODELS (No 'public' keyword for single file)
// ============================================================
class TeamMember {
    private int id;
    private String name;
    private String classLevel;

    public TeamMember(int id, String name, String classLevel) {
        this.id = id;
        this.name = name;
        this.classLevel = classLevel;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getClassLevel() { return classLevel; }

    @Override
    public String toString() {
        return String.format("  Member[ID=%d, Name=%s, Class=%s]", id, name, classLevel);
    }
}

class Member {
    private int id;
    private String name;
    private String phone;
    private int numberOfChildren;

    public Member(int id, String name, String phone, int numberOfChildren) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.numberOfChildren = numberOfChildren;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("Member[ID=%d, Name=%s, Phone=%s, Children=%d]",
                id, name, phone, numberOfChildren);
    }
}

class Sport {
    private String name;
    private int id;
    private int numberOfTeams;
    private List<TeamMember> teamMembers;

    public Sport(String name, int id, int numberOfTeams) {
        this.name = name;
        this.id = id;
        this.numberOfTeams = numberOfTeams;
        this.teamMembers = new ArrayList<>();
    }

    public void addTeamMember(TeamMember member) { teamMembers.add(member); }
    public String getName() { return name; }
    public int getId() { return id; }
    public List<TeamMember> getTeamMembers() { return teamMembers; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Sport[Name=%s, ID=%d, Teams=%d]", name, id, numberOfTeams));
        if (!teamMembers.isEmpty()) {
            sb.append("\n  Team Members:");
            for (TeamMember m : teamMembers)
                sb.append("\n").append(m.toString());
        }
        return sb.toString();
    }
}

class Club {
    private String name;
    private int branches;
    private String manager;
    private String location;
    private List<Member> members;
    private List<Sport> sports;

    public Club(String name, int branches, String manager, String location) {
        this.name = name;
        this.branches = branches;
        this.manager = manager;
        this.location = location;
        this.members = new ArrayList<>();
        this.sports = new ArrayList<>();
    }

    public void addMember(Member member) { members.add(member); }
    public void addSport(Sport sport) { sports.add(sport); }

    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("Club[Name=%s, Branches=%d, Manager=%s, Location=%s]",
                name, branches, manager, location);
    }
}

// ============================================================
// 2. ALGORITHMS (No 'public' keyword)
// ============================================================
class SortingAlgorithms {

    // BUBBLE SORT — Sort Clubs by Name — O(n²)
    public static void bubbleSortClubs(List<Club> clubs) {
        int n = clubs.size();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (clubs.get(j).getName().compareToIgnoreCase(clubs.get(j + 1).getName()) > 0) {
                    Club temp = clubs.get(j);
                    clubs.set(j, clubs.get(j + 1));
                    clubs.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // SELECTION SORT — Sort Members by ID — O(n²)
    public static void selectionSortMembers(List<Member> members) {
        int n = members.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (members.get(j).getId() < members.get(minIndex).getId())
                    minIndex = j;
            }
            if (minIndex != i) {
                Member temp = members.get(i);
                members.set(i, members.get(minIndex));
                members.set(minIndex, temp);
            }
        }
    }

    // MERGE SORT — Sort Sports by Name — O(n log n)
    public static void mergeSortSports(List<Sport> sports, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortSports(sports, left, mid);
            mergeSortSports(sports, mid + 1, right);
            mergeSports(sports, left, mid, right);
        }
    }

    private static void mergeSports(List<Sport> sports, int left, int mid, int right) {
        int leftSize  = mid - left + 1;
        int rightSize = right - mid;

        Sport[] leftArr  = new Sport[leftSize];
        Sport[] rightArr = new Sport[rightSize];

        for (int i = 0; i < leftSize; i++) leftArr[i] = sports.get(left + i);
        for (int j = 0; j < rightSize; j++) rightArr[j] = sports.get(mid + 1 + j);

        int i = 0, j = 0, k = left;
        while (i < leftSize && j < rightSize) {
            if (leftArr[i].getName().compareToIgnoreCase(rightArr[j].getName()) <= 0) {
                sports.set(k, leftArr[i]); i++;
            } else {
                sports.set(k, rightArr[j]); j++;
            }
            k++;
        }
        while (i < leftSize)  { sports.set(k, leftArr[i]);  i++; k++; }
        while (j < rightSize) { sports.set(k, rightArr[j]); j++; k++; }
    }

    // BINARY SEARCH — Search Club by Name — O(log n)
    public static Club binarySearchClubByName(List<Club> clubs, String targetName) {
        int low = 0, high = clubs.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = clubs.get(mid).getName().compareToIgnoreCase(targetName);
            if (cmp == 0)      return clubs.get(mid);
            else if (cmp < 0)  low = mid + 1;
            else               high = mid - 1;
        }
        return null;
    }

    // BINARY SEARCH — Search Member by ID — O(log n)
    public static Member binarySearchMemberById(List<Member> members, int targetId) {
        int low = 0, high = members.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = members.get(mid).getId();
            if (midId == targetId)     return members.get(mid);
            else if (midId < targetId) low = mid + 1;
            else                       high = mid - 1;
        }
        return null;
    }
}

// ============================================================
// 3. BACKEND SYSTEM MANAGER (Simplified, No console menu)
// ============================================================
class ClubSystem {
    private List<Club>   clubs   = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Sport>  sports  = new ArrayList<>();

    public List<Club>   getClubs()   { return clubs; }
    public List<Member> getMembers() { return members; }
    public List<Sport>  getSports()  { return sports; }

    // Integrated sort calls for the GUI
    public void sortClubsByName() { SortingAlgorithms.bubbleSortClubs(clubs); }
    public void sortMembersByID() { SortingAlgorithms.selectionSortMembers(members); }
    public void sortSportsByName() { SortingAlgorithms.mergeSortSports(sports, 0, sports.size() - 1); }

    public void insertInitialData() {
        // Reduced standard test data
        clubs.add(new Club("Ahly Club", 3, "Mohamed Ali", "Cairo"));
        clubs.add(new Club("Zamalek Club", 2, "Ahmed Hassan", "Giza"));
        clubs.add(new Club("Smouha Club", 1, "Sara Ibrahim", "Alexandria"));
        
        members.add(new Member(105, "Ahmed Salem", "01001112233", 2));
        members.add(new Member(203, "Fatima Khaled", "01112223344", 0));
        members.add(new Member(301, "Youssef Nour", "01223334455", 3));

        Sport s1 = new Sport("Football", 1, 4);
        s1.addTeamMember(new TeamMember(1, "Ali Mostafa", "Class A"));
        s1.addTeamMember(new TeamMember(2, "Omar समीर", "Class B"));
        
        Sport s2 = new Sport("Basketball", 2, 3);
        s2.addTeamMember(new TeamMember(5, "Sara Nour", "Class B"));
        
        sports.add(s1);
        sports.add(s2);
    }
}

// ============================================================
// 4. MAIN GUI SYSTEM (The ONLY public class in the file)
// ============================================================
public class ClubSystemGUI extends JFrame {

    private ClubSystem system;

    // Text areas to display data
    private JTextArea clubsDisplay;
    private JTextArea membersDisplay;
    private JTextArea sportsDisplay;

    public ClubSystemGUI() {
        // Initialize the backend system and load data
        system = new ClubSystem();
        system.insertInitialData();

        // Setup the Main Window
        setTitle("Club Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        // Create the Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Clubs", createClubsTab());
        tabbedPane.addTab("Members", createMembersTab());
        tabbedPane.addTab("Sports", createSportsTab());

        add(tabbedPane);
    }

    // --- CLUBS TAB ---
    private JPanel createClubsTab() {
        JPanel panel = new JPanel(new BorderLayout());

        clubsDisplay = new JTextArea();
        clubsDisplay.setEditable(false);
        clubsDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));
        panel.add(new JScrollPane(clubsDisplay), BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton btnAdd = new JButton("Add Club");
        JButton btnSort = new JButton("Sort by Name");
        JButton btnSearch = new JButton("Search by Name");

        controlPanel.add(btnAdd);
        controlPanel.add(btnSort);
        controlPanel.add(btnSearch);
        panel.add(controlPanel, BorderLayout.NORTH);

        // Link buttons directly to backend calls and refresh display
        btnAdd.addActionListener(e -> showAddClubDialog());
        btnSort.addActionListener(e -> {
            system.sortClubsByName();
            refreshClubsDisplay();
            JOptionPane.showMessageDialog(this, "Clubs sorted by name!");
        });
        btnSearch.addActionListener(e -> {
            system.sortClubsByName(); // Must sort before binary search
            String name = JOptionPane.showInputDialog(this, "Enter Club Name to search:");
            if (name != null && !name.trim().isEmpty()) {
                Club result = SortingAlgorithms.binarySearchClubByName(system.getClubs(), name);
                if (result != null) {
                    JOptionPane.showMessageDialog(this, "Found:\n" + result.toString(), "Search Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Club not found.", "Search Result", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        refreshClubsDisplay();
        return panel;
    }

    private void showAddClubDialog() {
        JTextField nameField = new JTextField();
        JTextField branchesField = new JTextField();
        JTextField managerField = new JTextField();
        JTextField locationField = new JTextField();

        Object[] message = {
            "Club Name:", nameField,
            "Branches:", branchesField,
            "Manager Name:", managerField,
            "Location:", locationField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Club", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                int branches = Integer.parseInt(branchesField.getText());
                String manager = managerField.getText();
                String location = locationField.getText();

                system.getClubs().add(new Club(name, branches, manager, location));
                refreshClubsDisplay();
                JOptionPane.showMessageDialog(this, "Club Added Successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number for branches!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshClubsDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== ALL CLUBS =====\n\n");
        for (Club c : system.getClubs()) {
            sb.append(c.toString()).append("\n");
        }
        clubsDisplay.setText(sb.toString());
    }

    // --- MEMBERS TAB ---
    private JPanel createMembersTab() {
        JPanel panel = new JPanel(new BorderLayout());

        membersDisplay = new JTextArea();
        membersDisplay.setEditable(false);
        membersDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));
        panel.add(new JScrollPane(membersDisplay), BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton btnAdd = new JButton("Add Member");
        JButton btnSort = new JButton("Sort by ID");
        JButton btnSearch = new JButton("Search by ID");

        controlPanel.add(btnAdd);
        controlPanel.add(btnSort);
        controlPanel.add(btnSearch);
        panel.add(controlPanel, BorderLayout.NORTH);

        // Link buttons directly to backend calls and refresh display
        btnAdd.addActionListener(e -> showAddMemberDialog());
        btnSort.addActionListener(e -> {
            system.sortMembersByID();
            refreshMembersDisplay();
            JOptionPane.showMessageDialog(this, "Members sorted by ID!");
        });
        btnSearch.addActionListener(e -> {
            system.sortMembersByID(); // Must sort before binary search
            try {
                String input = JOptionPane.showInputDialog(this, "Enter Member ID to search:");
                if (input != null && !input.trim().isEmpty()) {
                    int id = Integer.parseInt(input);
                    Member result = SortingAlgorithms.binarySearchMemberById(system.getMembers(), id);
                    if (result != null) {
                        JOptionPane.showMessageDialog(this, "Found:\n" + result.toString(), "Search Result", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "Member not found.", "Search Result", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        refreshMembersDisplay();
        return panel;
    }

    private void showAddMemberDialog() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField childrenField = new JTextField();

        Object[] message = {
            "Member ID:", idField,
            "Name:", nameField,
            "Phone:", phoneField,
            "Number of Children:", childrenField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Member", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String phone = phoneField.getText();
                int children = Integer.parseInt(childrenField.getText());

                system.getMembers().add(new Member(id, name, phone, children));
                refreshMembersDisplay();
                JOptionPane.showMessageDialog(this, "Member Added Successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number entered!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshMembersDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== ALL MEMBERS =====\n\n");
        for (Member m : system.getMembers()) {
            sb.append(m.toString()).append("\n");
        }
        membersDisplay.setText(sb.toString());
    }

    // --- SPORTS TAB ---
    private JPanel createSportsTab() {
        JPanel panel = new JPanel(new BorderLayout());

        sportsDisplay = new JTextArea();
        sportsDisplay.setEditable(false);
        sportsDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));
        panel.add(new JScrollPane(sportsDisplay), BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton btnSort = new JButton("Sort Sports by Name");

        controlPanel.add(btnSort);
        panel.add(controlPanel, BorderLayout.NORTH);

        // Simple sort integration and refresh display
        btnSort.addActionListener(e -> {
            system.sortSportsByName();
            refreshSportsDisplay();
            JOptionPane.showMessageDialog(this, "Sports sorted by Name!");
        });

        refreshSportsDisplay();
        return panel;
    }

    private void refreshSportsDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== ALL SPORTS =====\n\n");
        for (Sport s : system.getSports()) {
            sb.append(s.toString()).append("\n\n");
        }
        sportsDisplay.setText(sb.toString());
    }

    // ==========================================
    // MAIN METHOD TO LAUNCH GUI
    // ==========================================
    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (standard Swing practice)
        SwingUtilities.invokeLater(() -> {
            ClubSystemGUI gui = new ClubSystemGUI();
            gui.setVisible(true);
        });
    }
}