# 3D Print Job Computations Project

**This program takes in information about a 3D print job and computes cost, material, and scheduling estimates.**

Input required:

- project name
- grams of filament required for project
- estimated hours the print will take

Random Variables (per run):

- COST_PER_GRAM = random double in range \[0.03, 0.65)
- WASTE_PCT = random whole percent in range \[[2, 8]\]

Output:

- project label
- estimated filament cost (based on COST_PER_GRAM)
- estimated material waste (based on WASTE_PCT)
- estimated total grams required to print (based on WASTE_PCT)
- estimated print rate per hour
- recommended check-ins during the print

Clone the repository and in the directory run

```
>> javac PrintJobAL.java
>> java PrintJobAL < sampleIn.txt
```
