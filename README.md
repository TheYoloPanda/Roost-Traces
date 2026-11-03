# Roost Traces

NeoForge 1.21.1 companion mod for Ice and Fire CE, Create ReAutomated, and Create ReAutomated: Traces.

Roost Traces places one compatible Create ReAutomated node directly in each generated surface dragon roost. It registers that node with Create ReAutomated: Traces as a node-only Trace Finder target, without adding a visible trace outcrop or platform.

## Requirements

- Ice and Fire CE 2.0-beta.17 or newer
- Create ReAutomated 0.3.0 or newer
- Create ReAutomated: Traces 0.3.x
- Create 6 and its normal runtime dependencies

## Behavior

- Hooks Ice and Fire CE surface dragon roost generation.
- Places the node during worldgen when a safe roost-floor position is available.
- Suppresses the generic Traces surface outcrop for the roost node.
- Saves worldgen results with the generated chunk and registers them with the Trace index on the
  server thread when the chunk loads.
- Retries recoverable placement/index failures with a bounded per-tick budget. Roosts in
  unloaded chunks wait without using it.
- Never force-loads chunks.

## Node Pools

Each roost type draws from its own pool. The shipped defaults are:

| Roost | Nodes |
|-------|-------|
| Fire | `gold_node`, `copper_node` |
| Ice | `iron_node`, `zinc_node` |
| Lightning | `zinc_node`, `diamond_node` |

Nether-only nodes (`ancient_debris_node`, `nether_gold_node`), deepslate variants, and
`infinite_*` nodes are deliberately excluded.

Pools only use blocks the Trace Finder can track: blocks in `#createreautomated:ore_nodes` that
have a `trace_block_for_node` mapping from Create ReAutomated: Traces. Any other block is skipped
with a warning in the log, unless `registerInTraceIndex` is off.

### Changing the pools

The simplest customization point is the block tags:

```text
data/roosttraces/tags/block/fire_roost_nodes.json
data/roosttraces/tags/block/ice_roost_nodes.json
data/roosttraces/tags/block/lightning_roost_nodes.json
```

Use `"replace": false` to add nodes to a pool, or `"replace": true` to redefine it:

```json
{
  "replace": true,
  "values": ["createreautomated:diamond_node"]
}
```

Avoid pointing a pool at `#createreautomated:ore_nodes/<material>_nodes`: those tags
include the `infinite_*` nodes, which are an unlimited resource.

### Pool files

For full control, replace the pool file itself:

```text
data/roosttraces/roost_trace_node_pools/default.json
```

Selectors may be direct block ids or block tags:

```json
{
  "inherit_default": false,
  "default": ["#roosttraces:create_reautomated_nodes"],
  "fire": ["createreautomated:gold_node"],
  "ice": ["createreautomated:diamond_node"],
  "lightning": ["#my_pack:roost/lightning_nodes"]
}
```

`default` is only the safety net: it is used when a roost type resolves to an empty pool
(and `fallbackToDefaultPool` is on). Setting `"inherit_default": true` instead makes every
type pool the *union* of `default` and its own list, which is why the shipped file keeps it
`false`. The `nodes.inheritDefaultPool` config option can only turn inheritance off, never
on, so it has no effect unless a pack opts back in.

Choices are deterministic per roost seed. The bundled `roosttraces:default` pool file is applied
first. Other pool files are applied on top of it in resource-id order, and each one only replaces
the keys it sets.

## Config

Common config controls:

- placement enable/disable
- worldgen capture
- scan radius and candidate check budget
- bounded retry budget
- Trace index registration
- replaceable roost block ids
- datapack pool behavior

`existingPairRadius` remains readable for old config files but is no longer used by new placement.

Safe replaceable roost blocks can also be extended with:

```text
data/roosttraces/tags/block/roost_replaceable.json
```
