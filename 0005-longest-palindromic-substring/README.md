# 5. Longest Palindromic Substring

**Medium** · [LeetCode](https://leetcode.com/problems/longest-palindromic-substring/) · Two Pointers, String, Dynamic Programming, Manacher

| Solution | Runtime | Memory | Solved |
|---|---|---|---|
| [java](./solution.java) | 15 ms (beats 66.2%) | 42.1 MB (beats 99.8%) | 2025-01-08 |
| [python](./solution.py2.py) | 444 ms (beats 47.1%) | 12.2 MB (beats 50.1%) | 2026-12-03 |
| [python3](./solution.py) | 324 ms (beats 44.7%) | 19.3 MB (beats 17.0%) | 2026-12-03 |

## Problem

<p>Given a string <code>s</code>, return <em>the longest</em> <span data-keyword="palindromic-string"><em>palindromic</em></span> <span data-keyword="substring-nonempty"><em>substring</em></span> in <code>s</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;babad&quot;
<strong>Output:</strong> &quot;bab&quot;
<strong>Explanation:</strong> &quot;aba&quot; is also a valid answer.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;cbbd&quot;
<strong>Output:</strong> &quot;bb&quot;
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 1000</code></li>
	<li><code>s</code> consist of only digits and English letters.</li>
</ul>


---

_Problem statements belong to LeetCode and are included for personal reference. Solutions are my own. This repository is not affiliated with LeetCode._
