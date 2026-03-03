import pandas as pd
import tabulate as tb

file_content = pd.read_excel("info_lab5.xlsx", nrows=15, header=None)

rez = pd.DataFrame({
    'Variables': file_content.iloc[:,0].fillna(''),
    'Count': file_content.iloc[:,1].fillna(''),
    'Numbers': file_content.iloc[:,2].apply(lambda x: '' if pd.isna(x) else int(x)),
    'Extra-Variables': file_content.iloc[:,3].fillna('') + file_content.iloc[:,4].fillna(''),
    'Binary': file_content.iloc[:,6:25].map(lambda x: '' if pd.isna(x) else '.' if x == '.' else int(x)).astype(str).agg("".join, axis = 1),
})

print(tb.tabulate(rez, tablefmt="psql", floatfmt=".", headers="keys"))