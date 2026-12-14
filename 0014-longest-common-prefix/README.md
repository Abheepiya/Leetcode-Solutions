# 14. Longest Common Prefix

**Easy** · [LeetCode](https://leetcode.com/problems/longest-common-prefix/) · Array, String, Trie

| Solution | Runtime | Memory | Solved |
|---|---|---|---|
| [java](./solution.java) | 0 ms (beats 100.0%) | 41.8 MB (beats 99.6%) | 2024-12-28 |
| [python3](./solution.py) | 0 ms (beats 100.0%) | 19 MB (beats 87.3%) | 2026-12-14 |
| [python](./solution.py2.py) | 0 ms (beats 100.0%) | 12.2 MB (beats 55.6%) | 2026-12-14 |

## Problem

<p>Write a function to find the longest common prefix string amongst an array of strings.</p>

<p>If there is no common prefix, return an empty string <code>&quot;&quot;</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> strs = [&quot;flower&quot;,&quot;flow&quot;,&quot;flight&quot;]
<strong>Output:</strong> &quot;fl&quot;
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> strs = [&quot;dog&quot;,&quot;racecar&quot;,&quot;car&quot;]
<strong>Output:</strong> &quot;&quot;
<strong>Explanation:</strong> There is no common prefix among the input strings.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= strs.length &lt;= 200</code></li>
	<li><code>0 &lt;= strs[i].length &lt;= 200</code></li>
	<li><code>strs[i]</code> consists of only lowercase English letters if it is non-empty.</li>
</ul>


---

_Problem statements belong to LeetCode and are included for personal reference. Solutions are my own. This repository is not affiliated with LeetCode._
