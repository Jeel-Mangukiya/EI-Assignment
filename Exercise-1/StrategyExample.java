import java.util.*;
interface AllocationStrategy {
    Optional<Integer> allocate(List<Integer> desks);
}
class FirstAvailable implements AllocationStrategy {
    public Optional<Integer> allocate(List<Integer> desks){
        for(int i=0;i<desks.size();i++) if(desks.get(i)==0) return Optional.of(i);
        return Optional.empty();
    }
}
class RoundRobin implements AllocationStrategy {
    private int last = -1;
    public Optional<Integer> allocate(List<Integer> desks){
        int n = desks.size();
        for(int i=1;i<=n;i++){
            int idx = (last + i) % n;
            if(desks.get(idx)==0){ last = idx; return Optional.of(idx); }
        }
        return Optional.empty();
    }
}
class DeskAllocator {
    private AllocationStrategy strategy;
    public DeskAllocator(AllocationStrategy s){ this.strategy = s; }
    public void setStrategy(AllocationStrategy s){ this.strategy = s; }
    public Optional<Integer> allocate(List<Integer> desks){ return strategy.allocate(desks); }
}
class StrategyExample {
    public static void main(String[] args){
        List<Integer> desks = new ArrayList<>(Arrays.asList(1,0,0,1,0)); // 0 free, 1 occupied
        DeskAllocator allocator = new DeskAllocator(new FirstAvailable());
        System.out.println("FirstAvailable -> " + allocator.allocate(desks));
        allocator.setStrategy(new RoundRobin());
        System.out.println("RoundRobin -> " + allocator.allocate(desks));
    }
}
