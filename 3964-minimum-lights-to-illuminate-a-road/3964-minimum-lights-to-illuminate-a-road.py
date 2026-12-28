
class Solution:
    def minLights(self, lights):

        n = len(lights)

        diff = [0] * (n + 1)

        # Step 1: Mark existing bulb coverage
        for i in range(n):

            if lights[i] > 0:

                left = max(0, i - lights[i])
                right = min(n - 1, i + lights[i])

                diff[left] += 1
                diff[right + 1] -= 1

        # Step 2: Create visibility array
        visible = [False] * n

        active = 0

        for i in range(n):

            active += diff[i]

            if active > 0:
                visible[i] = True

        # Step 3: Install additional bulbs
        count = 0
        i = 0

        while i < n:

            if visible[i]:
                i += 1

            else:
                count += 1
                i += 3

        return count
