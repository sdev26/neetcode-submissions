class MedianFinder {
    PriorityQueue<Integer>minHeap;
    PriorityQueue<Integer>maxHeap;
    public MedianFinder() {
        minHeap=new PriorityQueue<>();
        maxHeap=new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        maxHeap.add(num);
        minHeap.add(maxHeap.poll());
        if(maxHeap.size()<minHeap.size()){
           maxHeap.add(minHeap.poll());
        }
    }
    
    public double findMedian() {
        if(maxHeap.size()>minHeap.size()){
            return (double)maxHeap.peek();
        }
        else{
            return((double)maxHeap.peek()+(double)minHeap.peek())/2.0;
        }
    }
}
