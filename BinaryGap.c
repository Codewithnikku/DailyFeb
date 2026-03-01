#include <stdio.h>

int binaryGap(int n)
{
    int maxGap = 0;
    int lastOnePos = -1;
    
    for (int pos = 0; n > 0; n >>= 1, pos++) {
        if (n & 1) {
            if (lastOnePos != -1) {
                maxGap = (pos - lastOnePos > maxGap) ? (pos - lastOnePos) : maxGap;
            }
            lastOnePos = pos;
        }
    }
    
    return maxGap;
}

int main()
{
    printf("%d", binaryGap(9));
    return 0;
}