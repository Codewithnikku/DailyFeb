int missingNum(int *arr, int size) {
    int res = size + 1;
    for (int i = 0; i < size; i++) {
        res ^= (i + 1) ^ arr[i];
    }
    return res;
}
