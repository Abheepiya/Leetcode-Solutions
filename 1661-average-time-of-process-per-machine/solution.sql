# Write your MySQL query statement below
# several machines each running the same number of processes.
#  Write a solution to find the average time each machine takes to complete a process.
# machine_id processing time as avg time

# time is the end- start one machine's all process should be found
# sum of all found / total number of processes

# outer for end inner for start gets the start and minus from end 
# machine id loop for it select the machine id and sum the process time

# process id of outer is = process id of inner & outer is end inner is start
# return this sub to select/total number of process

SELECT machine_id, Round((sum(duration)/COUNT(*)),3) as processing_time
FROM (
    SELECT A1.machine_id, A2.timestamp - A1.timestamp as duration
    FROM Activity A1
    JOIN Activity A2 ON A1.process_id = A2.process_id AND A1.machine_id = A2.machine_id
    WHERE A2.activity_type = "end" AND A1.activity_type = "start"
) AS processing_duration
GROUP BY machine_id;
