class Average {
    public double average(int[] salary) {
        int sum=0;
        double avg_sum=0;
        int t_sum=0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<=salary.length-1;i++){
            sum += salary[i];
            if (salary[i] < min) min = salary[i];
            if (salary[i] > max) max = salary[i];
        }
        t_sum=sum-min-max;
        avg_sum = (double) t_sum / (salary.length - 2);

        return avg_sum;
    }
}