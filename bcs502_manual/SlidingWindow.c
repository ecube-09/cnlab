#include <stdio.h>

int main(void) {
    int window, count, frames[50];

    printf("Enter window size: ");
    if (scanf("%d", &window) != 1 || window <= 0 || window > 50) return 1;
    printf("Enter number of frames: ");
    if (scanf("%d", &count) != 1 || count < 0 || count > 50) return 1;

    printf("Enter %d frames: ", count);
    for (int i = 0; i < count; i++) scanf("%d", &frames[i]);

    printf("\nFrames are sent in windows of %d; each window waits for an ACK.\n", window);
    for (int start = 0; start < count; start += window) {
        int end = start + window < count ? start + window : count;
        for (int i = start; i < end; i++) printf("%d ", frames[i]);
        printf("\nAcknowledgement received\n\n");
    }
    return 0;
}
