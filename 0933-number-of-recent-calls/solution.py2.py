class RecentCounter(object):
    def __init__(self):
        self.pings = []

    def bs(self, n, l, h):
        while l <= h:
            m = l + (h-l)//2

            if self.pings[m] >= n:
                h = m - 1
            else:
                l = m + 1

        return l

    def ping(self, t):
        self.pings.append(t)

        n = t - 3000
        s = len(self.pings)

        i = self.bs(n, 0, s-1)

        return s-i
