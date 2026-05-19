package minesweeper;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class MatchDataset {
	private SortedSet<MatchSummary> matches;
	
	public MatchDataset() {
		matches = new TreeSet<MatchSummary>();
	}
	public void addMatch(MatchSummary match) {
		matches.add(match);
	}
	public SortedSet<MatchSummary> getMatches(){
		
		return matches;
	}
	public double getAverageClicksByResult(String result) {
		
			return matches.stream()
				.filter(m->m.getResult().equals(result))
				.mapToInt(m->m.getTotalClicks())
				.average()
				.orElse(0.0);
				
	}
	public MatchSummary getMatchWithHighestClickRate() {
		return matches.stream()
	            .max(Comparator.comparing(m -> {

	                long vrijeme = m.getTimeMs();

	                if(vrijeme == 0) {
	                    vrijeme = 1;
	                }

	                return (double) m.getTotalClicks() / vrijeme;

	            }))
	            .orElse(null);
	}
	}
	
	
