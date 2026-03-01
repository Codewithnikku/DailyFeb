int* findUnion(int* a, int n, int* b, int m, int* returnSize) {
    int *res = (int*)malloc((n + m) * sizeof(int));
    int i = 0, j = 0, k = 0;
    
    while (i < n && j < m) {
        if (a[i] < b[j]) {
            if (k == 0 || res[k - 1] != a[i])
                res[k++] = a[i];
            i++;
        } else if (a[i] > b[j]) {
            if (k == 0 || res[k - 1] != b[j])
                res[k++] = b[j];
            j++;
        } else {
            if (k == 0 || res[k - 1] != a[i])
                res[k++] = a[i];
            i++;
            j++;
        }
    }
    
    while (i < n) {
        if (k == 0 || res[k - 1] != a[i])
            res[k++] = a[i];
        i++;
    }
    
    while (j < m) {
        if (k == 0 || res[k - 1] != b[j])
            res[k++] = b[j];
        j++;
    }
    
    *returnSize = k;
    return res;
}