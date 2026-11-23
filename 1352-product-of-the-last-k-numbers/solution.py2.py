class ProductOfNumbers(object):
    
    def __init__(self):
        # self.buffer = []
        self.buffer = [1]

    def add(self, num):
        """
        :type num: int
        :rtype: None
        """
        # self.buffer.append(num) : TLE
        
        if num == 0:
            self.buffer = [1]
        else:
            self.buffer.append(self.buffer[-1] * num)
        

    def getProduct(self, k):
        """
        :type k: int
        :rtype: int
        """
        n = len(self.buffer)
        # if (n == 0)
        if (n == 0 or k>=n):
            return 0

        product = self.buffer[-1] // self.buffer[-k-1]

        # TLE 
        # product = 1
        # for i in range (-1, -k-1, -1):
        #     product *= self.buffer[i]
        
        return product


# Your ProductOfNumbers object will be instantiated and called as such:
# obj = ProductOfNumbers()
# obj.add(num)
# param_2 = obj.getProduct(k)

# count = 0

# for i in range (-1, len(self.buffer)):
    # count+=1
    # if k == count:
    #     return product


# if len(self.buffer) == 0 and num == 0:
#             self.buffer = [1]
#         elif len(self.buffer) == 0:
#             self.buffer.append(num)
