package il.ac.tau.cs.software1.starfleet.model;
import java.util.Map;
import java.util.Comparator;
public class myRankComparator implements Comparator<Map.Entry<OfficerRank , Integer>> {
    @Override
    public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b){
        int count = Integer.compare(a.getValue(), b.getValue());
        if (count != 0){
            return count;
        }
        return a.getKey().compareTo(b.getKey());
    }
}
