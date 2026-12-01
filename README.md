# Simulating Co-evolution

This project is a software product line made using FeatureHouse that simulates evolution on simple creatures that move around in a simple world. The creatures need to find food to survive and procreate before their energy runs out and their genes either help or hinder them in this process. In this way we simulate natural selection where the ones most fit to survive and procreate, pass on their traits to the next generation.

## Experiments
In this section we detail several possible experiments you can do analogous to real world phenomena. When executing these experiments please keep in mind that these experiments are conducted in a very simple world and are probably not be reproducible in the real world. However, we can attempt to explain the phenomena in this simple world using biological theory as a kind of though experiment, which will improve our understanding of these biological theories.

## Implementation Details
In this section we go into detail about the way different things are implemented.
### Global structure
The visuals of the project are run using javafx and the config of the project is ran using a combination of FeatureHouse and a CentralConfig. In general 

### Creature behavior

## Configurable properties and their explanation
There are 2 types of configs. Those that are selected in FeatureHouse before running the project (these affect the code generated) and those that are (#TODO way to change config easily) changed in the central config of the project during runtime or based on a file (#TODO this does not work yet) (these are usually numbers affecting specific mechanics). We will clarify both of these below.
### FeatureHouse Configs

### Runtime Configs

## How to run
Build the project using FeatureHouse.
From the base folder, go into the `coevolution` folder and execute `mvn clean compile javafx:run` in a terminal.
