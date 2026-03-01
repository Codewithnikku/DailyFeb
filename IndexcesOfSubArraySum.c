int subarraySum(int* arr, int n, int target, int* res) {
    int start = 0;
    long long current_sum = 0;

    for (int i = 0; i < n; i++) {
        current_sum += arr[i];

        while (current_sum > target && start < i) {
            current_sum -= arr[start];
            start++;
        }

        if (current_sum == target) {
            res[0] = start + 1;
            res[1] = i + 1;
            return 1;
        }
    }

    return 0;
}