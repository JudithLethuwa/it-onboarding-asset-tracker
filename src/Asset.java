public class Asset {
    private int id;
    private String assetTag;
    private String assetType;
    private String status;
    private Integer assignedEmployeeId; // nullable
    private String assignedEmployeeName; // for display only, populated by joins

    public Asset(int id, String assetTag, String assetType, String status,
                 Integer assignedEmployeeId, String assignedEmployeeName) {
        this.id = id;
        this.assetTag = assetTag;
        this.assetType = assetType;
        this.status = status;
        this.assignedEmployeeId = assignedEmployeeId;
        this.assignedEmployeeName = assignedEmployeeName;
    }

    public int getId() { return id; }
    public String getAssetTag() { return assetTag; }
    public String getAssetType() { return assetType; }
    public String getStatus() { return status; }
    public Integer getAssignedEmployeeId() { return assignedEmployeeId; }
    public String getAssignedEmployeeName() { return assignedEmployeeName; }

    @Override
    public String toString() {
        String assignee = (assignedEmployeeName != null) ? assignedEmployeeName : "Unassigned";
        return String.format("[%d] %-10s | %-12s | Status: %-12s | Assigned to: %s",
                id, assetTag, assetType, status, assignee);
    }
}
