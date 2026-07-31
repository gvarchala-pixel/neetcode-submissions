class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
// Step 1 — pair position and speed together
double[][] cars = new double[position.length][2];
for(int i = 0; i < position.length; i++){
    cars[i][0] = position[i];
    cars[i][1] = speed[i];
}

// Step 2 — sort by position descending
Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

// Step 3 — iterate, compute time, apply stack logic
Deque<Double> stack = new ArrayDeque<>();
for(int i = 0; i < cars.length; i++){
    double time = (double)(target - cars[i][0]) / cars[i][1];
    if(stack.isEmpty() || time > stack.peek()){
        stack.push(time);
        }
    }  
    return stack.size(); 
}

}
