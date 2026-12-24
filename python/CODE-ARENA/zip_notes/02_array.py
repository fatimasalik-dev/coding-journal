
import numpy as np
# arr = [1, 2, 3, 4, 5, 7]
# zeros = [0 for _ in range(3)]
# ones = [1] * 5
# range_arr = list(range(0, 10, 2))
# print(arr)
# print(arr[1:4])
# print(arr[::-1]) # all but from end to start
# print(arr[::2]) # all but evey two item


# NumPy adds multi-dimensional indexing:
matrix =np.array([

 [1, 2, 3, 8, 9, 0],
 [4, 1, 6, 8, 0, 7]
])
print(matrix[1, 2])  # row , colum
print(matrix)
print("Shape:", matrix.shape)  # it tells that it is 2 * 6

# 3d array: 

arr_3d = np.array([
  #  0          1

#  0  1  2    0  1  2
[[1, 2, 3], [4, 5, 6]],   #---> 0
[[7, 8, 9],[10, 11, 12]]  # ---> 1
])
print(arr_3d)
print(arr_3d[0, 1, 2])  # gives 6
print(arr_3d[0, 0, 2])  # gives 3
print(arr_3d[0, 0, 0])  # gives 1
print(arr_3d[1, 1, 2])  # gives 12
print(arr_3d[1, :, -2])  # gives 

arr_3d.reshape(3, 2, 2)
# print(arr_3d)
print(arr_3d.T)
print(arr_3d.flatten())

#  Importing and Exporting Data
# CSV: read_csv(), to_csv()
# Excel: read_excel(), to_excel()
# JSON: read_json(), to_json()
# SQL: read_sql(), to_sql()
# Parquet: read_parquet(), to_parquet()
