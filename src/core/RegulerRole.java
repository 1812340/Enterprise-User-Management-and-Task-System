package core;

public final class RegulerRole implements Role{
    private final String teams;
    public RegulerRole (String teams){this.teams = teams;}
    public String getTeams(){return teams;}
    public String toString() { return "RegularUserRole{" + "team='" + teams + '\'' + '}'; }


}
